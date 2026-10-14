package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.text.Text;

/** One scheduled consolidation quota, with what the planners need to act on it. */
public final class ScheduledConsolidationQuota {
    private String code;
    private final String label;
    private final int sequence;
    private final double margin;
    private String country;
    private final double weight;
    private ScheduledConsolidationQuotaStatus status;

    public ScheduledConsolidationQuota(
            String code,
            String label,
            int sequence,
            double margin,
            String country,
            double weight,
            ScheduledConsolidationQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.margin = margin;
        this.country = country;
        this.weight = weight;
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

    public int getSequence() {
        return sequence;
    }

    public double getMargin() {
        return margin;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getWeight() {
        return weight;
    }

    public ScheduledConsolidationQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledConsolidationQuotaStatus status) {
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

    public boolean canMoveTo(ScheduledConsolidationQuotaStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ScheduledConsolidationQuotaStatus.REJECTED || next == ScheduledConsolidationQuotaStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == ScheduledConsolidationQuotaStatus.REJECTED || next == ScheduledConsolidationQuotaStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ScheduledConsolidationQuotaStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ScheduledConsolidationQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled consolidation quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedLoad() {
        return Math.round((margin - weight) * 100.0) / 100.0;
    }

    public ScheduledConsolidationQuota copy() {
        return new ScheduledConsolidationQuota(code, label, sequence, margin, country, weight, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
