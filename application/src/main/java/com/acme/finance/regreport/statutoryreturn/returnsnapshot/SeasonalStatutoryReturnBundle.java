package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.text.Text;

/** One seasonal statutory return bundle, with what the planners need to act on it. */
public final class SeasonalStatutoryReturnBundle {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private final double interestRate;
    private final String checksum;
    private final double fxRate;
    private final String label;
    private final String segment;
    private final String invoiceRef;
    private final double approvalLimit;
    private SeasonalStatutoryReturnBundleStatus status;

    public SeasonalStatutoryReturnBundle(
            String code,
            String name,
            int durationMinutes,
            double interestRate,
            String checksum,
            double fxRate,
            String label,
            String segment,
            String invoiceRef,
            double approvalLimit,
            SeasonalStatutoryReturnBundleStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.interestRate = interestRate;
        this.checksum = checksum;
        this.fxRate = fxRate;
        this.label = label;
        this.segment = segment;
        this.invoiceRef = invoiceRef;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public SeasonalStatutoryReturnBundleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalStatutoryReturnBundleStatus status) {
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

    public boolean canMoveTo(SeasonalStatutoryReturnBundleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SeasonalStatutoryReturnBundleStatus.IN_REVIEW || next == SeasonalStatutoryReturnBundleStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == SeasonalStatutoryReturnBundleStatus.REOPENED || next == SeasonalStatutoryReturnBundleStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == SeasonalStatutoryReturnBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalStatutoryReturnBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal statutory return bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal statutory return bundle", code);
    }

    public double netExposure() {
        return Math.round((approvalLimit - interestRate) * 100.0) / 100.0;
    }

    public SeasonalStatutoryReturnBundle copy() {
        return new SeasonalStatutoryReturnBundle(
                code,
                name,
                durationMinutes,
                interestRate,
                checksum,
                fxRate,
                label,
                segment,
                invoiceRef,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
