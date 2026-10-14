package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.kit.text.Text;

/** A receipt manifest as the receipt team keeps it. */
public final class ReceiptManifest {
    private final String code;
    private final String name;
    private final double floorValue;
    private final double interestRate;
    private final String reviewer;
    private final boolean active;
    private final boolean pinned;
    private final String checksum;
    private ReceiptManifestStatus status;

    public ReceiptManifest(
            String code,
            String name,
            double floorValue,
            double interestRate,
            String reviewer,
            boolean active,
            boolean pinned,
            String checksum,
            ReceiptManifestStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.interestRate = interestRate;
        this.reviewer = reviewer;
        this.active = active;
        this.pinned = pinned;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getChecksum() {
        return checksum;
    }

    public ReceiptManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptManifestStatus status) {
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

    public boolean canMoveTo(ReceiptManifestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ReceiptManifestStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReceiptManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedTotal() {
        return Math.round(interestRate * floorValue * 100.0) / 100.0;
    }

    public ReceiptManifest copy() {
        return new ReceiptManifest(code, name, floorValue, interestRate, reviewer, active, pinned, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
