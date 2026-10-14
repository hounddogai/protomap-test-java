package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.kit.text.Text;

/** A payment schedule draft as the payment schedule team keeps it. */
public final class PaymentScheduleDraft {
    private final String code;
    private final String title;
    private String ledgerCode;
    private String contactEmail;
    private int version;
    private PaymentScheduleDraftStatus status;

    public PaymentScheduleDraft(
            String code,
            String title,
            String ledgerCode,
            String contactEmail,
            int version,
            PaymentScheduleDraftStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.contactEmail = contactEmail;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public PaymentScheduleDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleDraftStatus status) {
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

    public boolean canMoveTo(PaymentScheduleDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PaymentScheduleDraftStatus.CLOSED;
            }
            case PENDING -> {
                return next == PaymentScheduleDraftStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PaymentScheduleDraftStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "payment schedule draft", code);
    }

    public double measuredValue() {
        return (double) version;
    }

    public PaymentScheduleDraft copy() {
        return new PaymentScheduleDraft(code, title, ledgerCode, contactEmail, version, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
