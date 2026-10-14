package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.text.Text;

/** A capped bank statement window as the bank statement team keeps it. */
public final class CappedBankStatementWindow {
    private final String code;
    private final String name;
    private int version;
    private final String ledgerCode;
    private final String checksum;
    private final int retries;
    private final double fxRate;
    private int updatedAt;
    private CappedBankStatementWindowStatus status;

    public CappedBankStatementWindow(
            String code,
            String name,
            int version,
            String ledgerCode,
            String checksum,
            int retries,
            double fxRate,
            int updatedAt,
            CappedBankStatementWindowStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.ledgerCode = ledgerCode;
        this.checksum = checksum;
        this.retries = retries;
        this.fxRate = fxRate;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getRetries() {
        return retries;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public CappedBankStatementWindowStatus getStatus() {
        return status;
    }

    public void setStatus(CappedBankStatementWindowStatus status) {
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

    public boolean canMoveTo(CappedBankStatementWindowStatus next) {
        switch (status) {
            case NEW -> {
                return next == CappedBankStatementWindowStatus.DONE || next == CappedBankStatementWindowStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CappedBankStatementWindowStatus.DONE || next == CappedBankStatementWindowStatus.FAILED;
            }
            case DONE -> {
                return next == CappedBankStatementWindowStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CappedBankStatementWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped bank statement window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "capped bank statement window", code);
    }

    public double netLoad() {
        return Math.round(((double) retries - fxRate) * 100.0) / 100.0;
    }

    public CappedBankStatementWindow copy() {
        return new CappedBankStatementWindow(
                code,
                name,
                version,
                ledgerCode,
                checksum,
                retries,
                fxRate,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
