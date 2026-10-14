package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.text.Text;

/** A manual fund mapping as the fund team keeps it. */
public final class ManualFundMapping {
    private final String code;
    private String label;
    private String region;
    private double score;
    private final String invoiceRef;
    private final boolean archived;
    private final String entityCode;
    private final String summary;
    private ManualFundMappingStatus status;

    public ManualFundMapping(
            String code,
            String label,
            String region,
            double score,
            String invoiceRef,
            boolean archived,
            String entityCode,
            String summary,
            ManualFundMappingStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.score = score;
        this.invoiceRef = invoiceRef;
        this.archived = archived;
        this.entityCode = entityCode;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getSummary() {
        return summary;
    }

    public ManualFundMappingStatus getStatus() {
        return status;
    }

    public void setStatus(ManualFundMappingStatus status) {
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

    public boolean canMoveTo(ManualFundMappingStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ManualFundMappingStatus.VALIDATED;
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
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualFundMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual fund mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return score;
    }

    public ManualFundMapping copy() {
        return new ManualFundMapping(code, label, region, score, invoiceRef, archived, entityCode, summary, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
