package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseNoticeRules {
    private RightOfUseNoticeRules() {}

    public static RightOfUseNoticeValidator defaultRightOfUseNoticeValidator() {
        return new RightOfUseNoticeValidator(
                new ArrayList<>(List.of(
                        new RightOfUseNoticeAllowedCodeRule(new ArrayList<>()),
                        new RightOfUseNoticeLabelLengthRule(16),
                        new RightOfUseNoticeCodePrefixRule("X"))));
    }
}
