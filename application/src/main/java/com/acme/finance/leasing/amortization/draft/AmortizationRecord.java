package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A amortization record. Its code is unique within a tenant. */
public final class AmortizationRecord {
    private final String code;
    private final String label;
    private final int graceDays;
    private final List<String> tags;
    private final double budget;
    private final String timezone;
    private AmortizationRecordStatus status;

    public AmortizationRecord(
            String code,
            String label,
            int graceDays,
            List<String> tags,
            double budget,
            String timezone,
            AmortizationRecordStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.tags = tags;
        this.budget = budget;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getBudget() {
        return budget;
    }

    public String getTimezone() {
        return timezone;
    }

    public AmortizationRecordStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AmortizationRecordStatus.REJECTED || next == AmortizationRecordStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedExposure() {
        return Math.round(((double) graceDays - budget) * 100.0) / 100.0;
    }

    public AmortizationRecord copy() {
        return new AmortizationRecord(code, label, graceDays, tags, budget, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
