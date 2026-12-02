package rs3.unpack.interfaces;

import rs3.util.Packet;

public class GroupBoxComponent extends Component {
    public int scrollwidth;
    public int scrollheight;
    public int unknown1;
    public int[] unknown2 = {0, 0, 0, 0};
    public int unknown3;
    public int[] unknown4 = {0, 0, 0, 0};
    public int trans;
    public int colour;
    public TextPart text = new TextPart();
    public SpritePart sprite1 = new SpritePart();
    public SpritePart sprite2 = new SpritePart();

    @Override
    protected void decodeSpecific(Packet packet) {
        scrollwidth = packet.g2();
        scrollheight = packet.g2();
        unknown1 = packet.g1();
        unknown2 = new int[]{packet.g1(), packet.g1(), packet.g1(), packet.g1()};
        unknown3 = packet.g1();
        unknown4 = new int[]{packet.g1(), packet.g1(), packet.g1(), packet.g1()};
        trans = packet.g1();
        colour = packet.g4s();
        text.decode(packet, version);
        sprite1.decode(packet, version);
        sprite2.decode(packet, version);
    }
}
