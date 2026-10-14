package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public final class PendingSweepNoticeRules {
    private PendingSweepNoticeRules() {}

    public static PendingSweepNoticeValidator defaultPendingSweepNoticeValidator() {
        return new PendingSweepNoticeValidator(
                new ArrayList<>(List.of(
                        new PendingSweepNoticePhoneLengthRule(32),
                        new PendingSweepNoticeCodePrefixRule("REF"),
                        new PendingSweepNoticeDescriptionLengthRule(3600),
                        new PendingSweepNoticeRequiredPhoneRule("pending sweep notice needs a value"),
                        new PendingSweepNoticeNameLengthRule(120))));
    }
}
