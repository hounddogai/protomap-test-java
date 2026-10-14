package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a global driver record and its current status. */
public final class GlobalDriverRecord {
    private String code;
    private final String label;
    private final String checksum;
    private final double maximum;
    private String invoiceRef;
    private final String title;
    private final double taxRate;
    private double margin;
    private final String segment;
    private int batchSize;
    private GlobalDriverRecordStatus status;

    public GlobalDriverRecord(
            String code,
            String label,
            String checksum,
            double maximum,
            String invoiceRef,
            String title,
            double taxRate,
            double margin,
            String segment,
            int batchSize,
            GlobalDriverRecordStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.maximum = maximum;
        this.invoiceRef = invoiceRef;
        this.title = title;
        this.taxRate = taxRate;
        this.margin = margin;
        this.segment = segment;
        this.batchSize = batchSize;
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

    public String getChecksum() {
        return checksum;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getSegment() {
        return segment;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public GlobalDriverRecordStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalDriverRecordStatus status) {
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

    public boolean canMoveTo(GlobalDriverRecordStatus next) {
        switch (status) {
            case CREATED -> {
                return next == GlobalDriverRecordStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == GlobalDriverRecordStatus.PUBLISHED;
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

    public void moveTo(GlobalDriverRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global driver record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netExposure() {
        return Math.round(margin * (double) batchSize * 100.0) / 100.0;
    }

    public GlobalDriverRecord copy() {
        return new GlobalDriverRecord(
                code,
                label,
                checksum,
                maximum,
                invoiceRef,
                title,
                taxRate,
                margin,
                segment,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
