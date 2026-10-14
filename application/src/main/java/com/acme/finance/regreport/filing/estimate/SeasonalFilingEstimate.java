package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal filing estimate and its current status. */
public final class SeasonalFilingEstimate {
    private String code;
    private String title;
    private final int valueDate;
    private final String fiscalPeriod;
    private final double approvalLimit;
    private final boolean archived;
    private String reviewer;
    private final int sequence;
    private final String costCenter;
    private final int capacity;
    private SeasonalFilingEstimateStatus status;

    public SeasonalFilingEstimate(
            String code,
            String title,
            int valueDate,
            String fiscalPeriod,
            double approvalLimit,
            boolean archived,
            String reviewer,
            int sequence,
            String costCenter,
            int capacity,
            SeasonalFilingEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.fiscalPeriod = fiscalPeriod;
        this.approvalLimit = approvalLimit;
        this.archived = archived;
        this.reviewer = reviewer;
        this.sequence = sequence;
        this.costCenter = costCenter;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getCapacity() {
        return capacity;
    }

    public SeasonalFilingEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalFilingEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalFilingEstimateStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SeasonalFilingEstimateStatus.COMPLETED || next == SeasonalFilingEstimateStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalFilingEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal filing estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal filing estimate", code);
    }

    public double weightedLoad() {
        return Math.round((double) capacity * (double) valueDate * 100.0) / 100.0;
    }

    public SeasonalFilingEstimate copy() {
        return new SeasonalFilingEstimate(
                code,
                title,
                valueDate,
                fiscalPeriod,
                approvalLimit,
                archived,
                reviewer,
                sequence,
                costCenter,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
