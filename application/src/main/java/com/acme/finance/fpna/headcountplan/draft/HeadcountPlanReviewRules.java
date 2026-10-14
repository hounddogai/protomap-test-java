package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanReviewRules {
    private HeadcountPlanReviewRules() {}

    public static HeadcountPlanReviewValidator defaultHeadcountPlanReviewValidator() {
        return new HeadcountPlanReviewValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanReviewExternalRefLengthRule(64),
                        new HeadcountPlanReviewCodePrefixRule("REF"),
                        new HeadcountPlanReviewRequiredSegmentRule("headcount plan review needs this field"),
                        new HeadcountPlanReviewRequiredTitleRule("headcount plan review needs this field"))));
    }
}
