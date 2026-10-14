package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.text.Text;

/** One batched exposure segment, with what the planners need to act on it. */
public final class BatchedExposureSegment {
    private final String code;
    private final String label;
    private final boolean approved;
    private final double amount;
    private final String costCenter;
    private final double fxRate;
    private final String ledgerCode;
    private final double ratio;
    private final double threshold;
    private final String invoiceRef;
    private BatchedExposureSegmentStatus status;

    public BatchedExposureSegment(
            String code,
            String label,
            boolean approved,
            double amount,
            String costCenter,
            double fxRate,
            String ledgerCode,
            double ratio,
            double threshold,
            String invoiceRef,
            BatchedExposureSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.amount = amount;
        this.costCenter = costCenter;
        this.fxRate = fxRate;
        this.ledgerCode = ledgerCode;
        this.ratio = ratio;
        this.threshold = threshold;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getAmount() {
        return amount;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getRatio() {
        return ratio;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public BatchedExposureSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedExposureSegmentStatus status) {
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

    public boolean canMoveTo(BatchedExposureSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == BatchedExposureSegmentStatus.COMPLETED || next == BatchedExposureSegmentStatus.CANCELLED;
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
                return next == BatchedExposureSegmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(BatchedExposureSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched exposure segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netLoad() {
        return Math.round((amount - threshold) * 100.0) / 100.0;
    }

    public BatchedExposureSegment copy() {
        return new BatchedExposureSegment(
                code,
                label,
                approved,
                amount,
                costCenter,
                fxRate,
                ledgerCode,
                ratio,
                threshold,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
