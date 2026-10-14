package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.text.Text;

/** The record of a legacy plan version draft and its current status. */
public final class LegacyPlanVersionDraft {
    private String code;
    private String label;
    private double discount;
    private double exposure;
    private String segment;
    private double score;
    private LegacyPlanVersionDraftStatus status;

    public LegacyPlanVersionDraft(
            String code,
            String label,
            double discount,
            double exposure,
            String segment,
            double score,
            LegacyPlanVersionDraftStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.exposure = exposure;
        this.segment = segment;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public LegacyPlanVersionDraftStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPlanVersionDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyPlanVersionDraftStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LegacyPlanVersionDraftStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == LegacyPlanVersionDraftStatus.PUBLISHED || next == LegacyPlanVersionDraftStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == LegacyPlanVersionDraftStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyPlanVersionDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy plan version draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(discount * exposure * 100.0) / 100.0;
    }

    public LegacyPlanVersionDraft copy() {
        return new LegacyPlanVersionDraft(code, label, discount, exposure, segment, score, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
