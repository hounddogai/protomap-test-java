package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.text.Text;

/** A scheduled payment schedule score. Its code is unique within a tenant. */
public final class ScheduledPaymentScheduleScore {
    private String code;
    private String name;
    private final String costCenter;
    private String locale;
    private final String ownerId;
    private final String currency;
    private final String unit;
    private double interestRate;
    private final int sequence;
    private final String entityCode;
    private double taxRate;
    private ScheduledPaymentScheduleScoreStatus status;

    public ScheduledPaymentScheduleScore(
            String code,
            String name,
            String costCenter,
            String locale,
            String ownerId,
            String currency,
            String unit,
            double interestRate,
            int sequence,
            String entityCode,
            double taxRate,
            ScheduledPaymentScheduleScoreStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.locale = locale;
        this.ownerId = ownerId;
        this.currency = currency;
        this.unit = unit;
        this.interestRate = interestRate;
        this.sequence = sequence;
        this.entityCode = entityCode;
        this.taxRate = taxRate;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getCurrency() {
        return currency;
    }

    public String getUnit() {
        return unit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getSequence() {
        return sequence;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public ScheduledPaymentScheduleScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPaymentScheduleScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledPaymentScheduleScoreStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ScheduledPaymentScheduleScoreStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledPaymentScheduleScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled payment schedule score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled payment schedule score", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) sequence + interestRate) * 100.0) / 100.0;
    }

    public ScheduledPaymentScheduleScore copy() {
        return new ScheduledPaymentScheduleScore(
                code,
                name,
                costCenter,
                locale,
                ownerId,
                currency,
                unit,
                interestRate,
                sequence,
                entityCode,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
