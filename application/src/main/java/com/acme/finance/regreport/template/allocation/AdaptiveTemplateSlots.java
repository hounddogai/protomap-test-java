package com.acme.finance.regreport.template.allocation;

public final class AdaptiveTemplateSlots {
    private AdaptiveTemplateSlots() {}

    /** Starts a adaptive template slot in status open. */
    public static AdaptiveTemplateSlot newAdaptiveTemplateSlot(String code, String name) {
        return new AdaptiveTemplateSlot(code, name, 0, "", 0.0, "", "", 0, AdaptiveTemplateSlotStatus.OPEN);
    }
}
