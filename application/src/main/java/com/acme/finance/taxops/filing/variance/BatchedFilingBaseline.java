package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.text.Text;

/** One batched filing baseline, with what the planners need to act on it. */
public final class BatchedFilingBaseline {
    private String code;
    private final String name;
    private final double interestRate;
    private String notes;
    private int expiresAt;
    private int durationMinutes;
    private String segment;
    private final String invoiceRef;
    private final String contactEmail;
    private int createdAt;
    private final String timezone;
    private BatchedFilingBaselineStatus status;

    public BatchedFilingBaseline(
            String code,
            String name,
            double interestRate,
            String notes,
            int expiresAt,
            int durationMinutes,
            String segment,
            String invoiceRef,
            String contactEmail,
            int createdAt,
            String timezone,
            BatchedFilingBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.notes = notes;
        this.expiresAt = expiresAt;
        this.durationMinutes = durationMinutes;
        this.segment = segment;
        this.invoiceRef = invoiceRef;
        this.contactEmail = contactEmail;
        this.createdAt = createdAt;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public BatchedFilingBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedFilingBaselineStatus status) {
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

    public boolean canMoveTo(BatchedFilingBaselineStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == BatchedFilingBaselineStatus.RESOLVED || next == BatchedFilingBaselineStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == BatchedFilingBaselineStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(BatchedFilingBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched filing baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netExposure() {
        return Math.round(((double) durationMinutes - interestRate) * 100.0) / 100.0;
    }

    public BatchedFilingBaseline copy() {
        return new BatchedFilingBaseline(
                code,
                name,
                interestRate,
                notes,
                expiresAt,
                durationMinutes,
                segment,
                invoiceRef,
                contactEmail,
                createdAt,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
