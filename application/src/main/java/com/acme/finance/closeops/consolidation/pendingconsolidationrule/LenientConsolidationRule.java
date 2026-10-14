package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import com.acme.finance.kit.text.Text;

/** One lenient consolidation rule, with what the planners need to act on it. */
public final class LenientConsolidationRule {
    private final String code;
    private final String label;
    private final int durationMinutes;
    private final String phone;
    private final double ratio;
    private LenientConsolidationRuleStatus status;

    public LenientConsolidationRule(
            String code,
            String label,
            int durationMinutes,
            String phone,
            double ratio,
            LenientConsolidationRuleStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.phone = phone;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getPhone() {
        return phone;
    }

    public double getRatio() {
        return ratio;
    }

    public LenientConsolidationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientConsolidationRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientConsolidationRuleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LenientConsolidationRuleStatus.ACTIVE || next == LenientConsolidationRuleStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == LenientConsolidationRuleStatus.ACTIVE || next == LenientConsolidationRuleStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == LenientConsolidationRuleStatus.SUSPENDED || next == LenientConsolidationRuleStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientConsolidationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient consolidation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient consolidation rule", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) durationMinutes + ratio) * 100.0) / 100.0;
    }

    public LenientConsolidationRule copy() {
        return new LenientConsolidationRule(code, label, durationMinutes, phone, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
