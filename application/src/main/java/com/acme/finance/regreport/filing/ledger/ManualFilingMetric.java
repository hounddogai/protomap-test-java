package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.text.Text;

/** A manual filing metric as the filing team keeps it. */
public final class ManualFilingMetric {
    private final String code;
    private final String name;
    private final double approvalLimit;
    private final String title;
    private final String checksum;
    private final String segment;
    private final double maximum;
    private final double budget;
    private ManualFilingMetricStatus status;

    public ManualFilingMetric(
            String code,
            String name,
            double approvalLimit,
            String title,
            String checksum,
            String segment,
            double maximum,
            double budget,
            ManualFilingMetricStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.title = title;
        this.checksum = checksum;
        this.segment = segment;
        this.maximum = maximum;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getTitle() {
        return title;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getSegment() {
        return segment;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getBudget() {
        return budget;
    }

    public ManualFilingMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ManualFilingMetricStatus status) {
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

    public boolean canMoveTo(ManualFilingMetricStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ManualFilingMetricStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualFilingMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual filing metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveValue() {
        return Math.round(budget * maximum * 100.0) / 100.0;
    }

    public ManualFilingMetric copy() {
        return new ManualFilingMetric(code, name, approvalLimit, title, checksum, segment, maximum, budget, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
