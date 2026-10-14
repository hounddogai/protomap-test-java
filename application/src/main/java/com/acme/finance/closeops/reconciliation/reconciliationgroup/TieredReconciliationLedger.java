package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.text.Text;

/** The record of a tiered reconciliation ledger and its current status. */
public final class TieredReconciliationLedger {
    private final String code;
    private final String name;
    private final String costCenter;
    private final String channel;
    private int revision;
    private final String title;
    private final String externalRef;
    private final int limit;
    private TieredReconciliationLedgerStatus status;

    public TieredReconciliationLedger(
            String code,
            String name,
            String costCenter,
            String channel,
            int revision,
            String title,
            String externalRef,
            int limit,
            TieredReconciliationLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.channel = channel;
        this.revision = revision;
        this.title = title;
        this.externalRef = externalRef;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getChannel() {
        return channel;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getTitle() {
        return title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getLimit() {
        return limit;
    }

    public TieredReconciliationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(TieredReconciliationLedgerStatus status) {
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

    public boolean canMoveTo(TieredReconciliationLedgerStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == TieredReconciliationLedgerStatus.DONE;
            }
            case DONE -> {
                return next == TieredReconciliationLedgerStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TieredReconciliationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered reconciliation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedTotal() {
        return Math.round(((double) limit - (double) revision) * 100.0) / 100.0;
    }

    public TieredReconciliationLedger copy() {
        return new TieredReconciliationLedger(
                code,
                name,
                costCenter,
                channel,
                revision,
                title,
                externalRef,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
