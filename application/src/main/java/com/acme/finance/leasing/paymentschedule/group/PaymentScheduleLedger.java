package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.text.Text;

/** One payment schedule ledger, with what the planners need to act on it. */
public final class PaymentScheduleLedger {
    private String code;
    private final String name;
    private final String category;
    private int revision;
    private final int sequence;
    private String costCenter;
    private final String glAccount;
    private final int version;
    private final int capacity;
    private final String currency;
    private final String ledgerCode;
    private PaymentScheduleLedgerStatus status;

    public PaymentScheduleLedger(
            String code,
            String name,
            String category,
            int revision,
            int sequence,
            String costCenter,
            String glAccount,
            int version,
            int capacity,
            String currency,
            String ledgerCode,
            PaymentScheduleLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.revision = revision;
        this.sequence = sequence;
        this.costCenter = costCenter;
        this.glAccount = glAccount;
        this.version = version;
        this.capacity = capacity;
        this.currency = currency;
        this.ledgerCode = ledgerCode;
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

    public String getCategory() {
        return category;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getVersion() {
        return version;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCurrency() {
        return currency;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public PaymentScheduleLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleLedgerStatus status) {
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

    public boolean canMoveTo(PaymentScheduleLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PaymentScheduleLedgerStatus.PUBLISHED || next == PaymentScheduleLedgerStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PaymentScheduleLedgerStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((double) sequence * (double) version * 100.0) / 100.0;
    }

    public PaymentScheduleLedger copy() {
        return new PaymentScheduleLedger(
                code,
                name,
                category,
                revision,
                sequence,
                costCenter,
                glAccount,
                version,
                capacity,
                currency,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
