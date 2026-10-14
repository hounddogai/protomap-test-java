package com.acme.finance.fpna.variance.template;

import com.acme.finance.kit.text.Text;

/** A regional variance agreement as the variance team keeps it. */
public final class RegionalVarianceAgreement {
    private String code;
    private String title;
    private String invoiceRef;
    private final int retries;
    private String ledgerCode;
    private int endsAt;
    private final String country;
    private final String currency;
    private int revision;
    private double minimum;
    private RegionalVarianceAgreementStatus status;

    public RegionalVarianceAgreement(
            String code,
            String title,
            String invoiceRef,
            int retries,
            String ledgerCode,
            int endsAt,
            String country,
            String currency,
            int revision,
            double minimum,
            RegionalVarianceAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.retries = retries;
        this.ledgerCode = ledgerCode;
        this.endsAt = endsAt;
        this.country = country;
        this.currency = currency;
        this.revision = revision;
        this.minimum = minimum;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getRetries() {
        return retries;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getCountry() {
        return country;
    }

    public String getCurrency() {
        return currency;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public RegionalVarianceAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalVarianceAgreementStatus status) {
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

    public boolean canMoveTo(RegionalVarianceAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == RegionalVarianceAgreementStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == RegionalVarianceAgreementStatus.SUSPENDED || next == RegionalVarianceAgreementStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == RegionalVarianceAgreementStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RegionalVarianceAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional variance agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedVolume() {
        return Math.round(((double) endsAt + minimum) * 100.0) / 100.0;
    }

    public RegionalVarianceAgreement copy() {
        return new RegionalVarianceAgreement(
                code,
                title,
                invoiceRef,
                retries,
                ledgerCode,
                endsAt,
                country,
                currency,
                revision,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
