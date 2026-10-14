package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.text.Text;

/** A capped bank statement digest. Its code is unique within a tenant. */
public final class CappedBankStatementDigest {
    private String code;
    private final String name;
    private int windowDays;
    private int revision;
    private String counterparty;
    private String contactEmail;
    private final double weight;
    private double exposure;
    private final String ledgerCode;
    private CappedBankStatementDigestStatus status;

    public CappedBankStatementDigest(
            String code,
            String name,
            int windowDays,
            int revision,
            String counterparty,
            String contactEmail,
            double weight,
            double exposure,
            String ledgerCode,
            CappedBankStatementDigestStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.revision = revision;
        this.counterparty = counterparty;
        this.contactEmail = contactEmail;
        this.weight = weight;
        this.exposure = exposure;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getWeight() {
        return weight;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public CappedBankStatementDigestStatus getStatus() {
        return status;
    }

    public void setStatus(CappedBankStatementDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedBankStatementDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == CappedBankStatementDigestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CappedBankStatementDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped bank statement digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveVolume() {
        return Math.round((weight + (double) windowDays) * 100.0) / 100.0;
    }

    public CappedBankStatementDigest copy() {
        return new CappedBankStatementDigest(
                code,
                name,
                windowDays,
                revision,
                counterparty,
                contactEmail,
                weight,
                exposure,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
