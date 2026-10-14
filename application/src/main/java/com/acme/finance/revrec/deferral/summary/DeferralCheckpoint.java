package com.acme.finance.revrec.deferral.summary;

import com.acme.finance.kit.text.Text;

/** A deferral checkpoint. Its code is unique within a tenant. */
public final class DeferralCheckpoint {
    private final String code;
    private final String name;
    private int revision;
    private final String counterparty;
    private final String checksum;
    private final double taxRate;
    private final String label;
    private DeferralCheckpointStatus status;

    public DeferralCheckpoint(
            String code,
            String name,
            int revision,
            String counterparty,
            String checksum,
            double taxRate,
            String label,
            DeferralCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.counterparty = counterparty;
        this.checksum = checksum;
        this.taxRate = taxRate;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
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

    public String getChecksum() {
        return checksum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getLabel() {
        return label;
    }

    public DeferralCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DeferralCheckpointStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DeferralCheckpointStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DeferralCheckpointStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == DeferralCheckpointStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DeferralCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(taxRate * (double) revision * 100.0) / 100.0;
    }

    public DeferralCheckpoint copy() {
        return new DeferralCheckpoint(code, name, revision, counterparty, checksum, taxRate, label, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
