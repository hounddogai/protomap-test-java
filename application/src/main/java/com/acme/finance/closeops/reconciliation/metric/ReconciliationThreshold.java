package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.text.Text;

/** A reconciliation threshold. Its code is unique within a tenant. */
public final class ReconciliationThreshold {
    private final String code;
    private final String title;
    private final double weight;
    private final double maximum;
    private final String ledgerCode;
    private final double principal;
    private final String checksum;
    private ReconciliationThresholdStatus status;

    public ReconciliationThreshold(
            String code,
            String title,
            double weight,
            double maximum,
            String ledgerCode,
            double principal,
            String checksum,
            ReconciliationThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.maximum = maximum;
        this.ledgerCode = ledgerCode;
        this.principal = principal;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getWeight() {
        return weight;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getChecksum() {
        return checksum;
    }

    public ReconciliationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationThresholdStatus status) {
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

    public boolean canMoveTo(ReconciliationThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ReconciliationThresholdStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == ReconciliationThresholdStatus.ACTIVE || next == ReconciliationThresholdStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ReconciliationThresholdStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedTotal() {
        return Math.round((maximum + weight) * 100.0) / 100.0;
    }

    public ReconciliationThreshold copy() {
        return new ReconciliationThreshold(code, title, weight, maximum, ledgerCode, principal, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
