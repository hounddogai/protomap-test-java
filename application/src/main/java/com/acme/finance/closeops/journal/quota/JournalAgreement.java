package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.text.Text;

/** A journal agreement. Its code is unique within a tenant. */
public final class JournalAgreement {
    private final String code;
    private final String label;
    private final String invoiceRef;
    private final double minimum;
    private final double amount;
    private final String country;
    private final String checksum;
    private final int windowDays;
    private final String region;
    private int endsAt;
    private final double maximum;
    private JournalAgreementStatus status;

    public JournalAgreement(
            String code,
            String label,
            String invoiceRef,
            double minimum,
            double amount,
            String country,
            String checksum,
            int windowDays,
            String region,
            int endsAt,
            double maximum,
            JournalAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.minimum = minimum;
        this.amount = amount;
        this.country = country;
        this.checksum = checksum;
        this.windowDays = windowDays;
        this.region = region;
        this.endsAt = endsAt;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getAmount() {
        return amount;
    }

    public String getCountry() {
        return country;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getRegion() {
        return region;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public JournalAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(JournalAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalAgreementStatus next) {
        switch (status) {
            case NEW -> {
                return next == JournalAgreementStatus.QUEUED || next == JournalAgreementStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == JournalAgreementStatus.DONE || next == JournalAgreementStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(JournalAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "journal agreement", code);
    }

    public double adjustedExposure() {
        return Math.round((minimum + (double) windowDays) * 100.0) / 100.0;
    }

    public JournalAgreement copy() {
        return new JournalAgreement(
                code,
                label,
                invoiceRef,
                minimum,
                amount,
                country,
                checksum,
                windowDays,
                region,
                endsAt,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
