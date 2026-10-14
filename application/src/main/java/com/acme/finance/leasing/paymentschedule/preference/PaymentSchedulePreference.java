package com.acme.finance.leasing.paymentschedule.preference;

import com.acme.finance.kit.text.Text;

/** A payment schedule preference as the payment schedule team keeps it. */
public final class PaymentSchedulePreference {
    private String code;
    private final String title;
    private final String region;
    private final double weight;
    private String locale;
    private final String ledgerCode;
    private final int quantity;
    private int revision;
    private PaymentSchedulePreferenceStatus status;

    public PaymentSchedulePreference(
            String code,
            String title,
            String region,
            double weight,
            String locale,
            String ledgerCode,
            int quantity,
            int revision,
            PaymentSchedulePreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.weight = weight;
        this.locale = locale;
        this.ledgerCode = ledgerCode;
        this.quantity = quantity;
        this.revision = revision;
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

    public String getRegion() {
        return region;
    }

    public double getWeight() {
        return weight;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public PaymentSchedulePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentSchedulePreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PaymentSchedulePreferenceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PaymentSchedulePreferenceStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PaymentSchedulePreferenceStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PaymentSchedulePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveValue() {
        return Math.round((double) quantity * weight * 100.0) / 100.0;
    }

    public PaymentSchedulePreference copy() {
        return new PaymentSchedulePreference(
                code,
                title,
                region,
                weight,
                locale,
                ledgerCode,
                quantity,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
