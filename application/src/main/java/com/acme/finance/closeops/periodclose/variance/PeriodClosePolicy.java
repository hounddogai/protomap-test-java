package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A period close policy. Its code is unique within a tenant. */
public final class PeriodClosePolicy {
    private String code;
    private String label;
    private final List<String> tags;
    private final int windowDays;
    private int valueDate;
    private final boolean active;
    private PeriodClosePolicyStatus status;

    public PeriodClosePolicy(
            String code,
            String label,
            List<String> tags,
            int windowDays,
            int valueDate,
            boolean active,
            PeriodClosePolicyStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.windowDays = windowDays;
        this.valueDate = valueDate;
        this.active = active;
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

    public List<String> getTags() {
        return tags;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public boolean isActive() {
        return active;
    }

    public PeriodClosePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodClosePolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PeriodClosePolicyStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PeriodClosePolicyStatus.IN_REVIEW || next == PeriodClosePolicyStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == PeriodClosePolicyStatus.RESOLVED || next == PeriodClosePolicyStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == PeriodClosePolicyStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PeriodClosePolicyStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PeriodClosePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netTotal() {
        return Math.round(((double) valueDate + (double) windowDays) * 100.0) / 100.0;
    }

    public PeriodClosePolicy copy() {
        return new PeriodClosePolicy(code, label, tags, windowDays, valueDate, active, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
