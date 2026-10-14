package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.kit.text.Text;

/** A remeasurement template. Its code is unique within a tenant. */
public final class RemeasurementTemplate {
    private String code;
    private final String title;
    private final int bookingDate;
    private String fiscalPeriod;
    private String contactEmail;
    private final double interestRate;
    private final int batchSize;
    private RemeasurementTemplateStatus status;

    public RemeasurementTemplate(
            String code,
            String title,
            int bookingDate,
            String fiscalPeriod,
            String contactEmail,
            double interestRate,
            int batchSize,
            RemeasurementTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.fiscalPeriod = fiscalPeriod;
        this.contactEmail = contactEmail;
        this.interestRate = interestRate;
        this.batchSize = batchSize;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public RemeasurementTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementTemplateStatus status) {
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

    public boolean canMoveTo(RemeasurementTemplateStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RemeasurementTemplateStatus.IN_PROGRESS || next == RemeasurementTemplateStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == RemeasurementTemplateStatus.COMPLETED || next == RemeasurementTemplateStatus.CANCELLED;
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

    public void moveTo(RemeasurementTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "remeasurement template", code);
    }

    public double projectedValue() {
        return Math.round(((double) batchSize - interestRate) * 100.0) / 100.0;
    }

    public RemeasurementTemplate copy() {
        return new RemeasurementTemplate(
                code,
                title,
                bookingDate,
                fiscalPeriod,
                contactEmail,
                interestRate,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
