package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.text.Text;

/** A deferral ledger as the deferral team keeps it. */
public final class DeferralLedger {
    private String code;
    private String name;
    private int createdAt;
    private int batchSize;
    private final int endsAt;
    private DeferralLedgerStatus status;

    public DeferralLedger(
            String code,
            String name,
            int createdAt,
            int batchSize,
            int endsAt,
            DeferralLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.batchSize = batchSize;
        this.endsAt = endsAt;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public DeferralLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralLedgerStatus status) {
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

    public boolean canMoveTo(DeferralLedgerStatus next) {
        switch (status) {
            case NEW -> {
                return next == DeferralLedgerStatus.QUEUED || next == DeferralLedgerStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == DeferralLedgerStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(DeferralLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "deferral ledger", code);
    }

    public double netValue() {
        return Math.round(((double) batchSize - (double) createdAt) * 100.0) / 100.0;
    }

    public DeferralLedger copy() {
        return new DeferralLedger(code, name, createdAt, batchSize, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
