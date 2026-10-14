package com.acme.finance.cashmgmt.pool.ledger;

import com.acme.finance.kit.text.Text;

/** One fallback pool ledger, with what the planners need to act on it. */
public final class FallbackPoolLedger {
    private final String code;
    private final String name;
    private final double maximum;
    private int version;
    private final String externalRef;
    private double discount;
    private String title;
    private final String description;
    private final boolean archived;
    private final String notes;
    private FallbackPoolLedgerStatus status;

    public FallbackPoolLedger(
            String code,
            String name,
            double maximum,
            int version,
            String externalRef,
            double discount,
            String title,
            String description,
            boolean archived,
            String notes,
            FallbackPoolLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.version = version;
        this.externalRef = externalRef;
        this.discount = discount;
        this.title = title;
        this.description = description;
        this.archived = archived;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getNotes() {
        return notes;
    }

    public FallbackPoolLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPoolLedgerStatus status) {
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

    public boolean canMoveTo(FallbackPoolLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FallbackPoolLedgerStatus.APPROVED || next == FallbackPoolLedgerStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackPoolLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback pool ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round((maximum - discount) * 100.0) / 100.0;
    }

    public FallbackPoolLedger copy() {
        return new FallbackPoolLedger(
                code,
                name,
                maximum,
                version,
                externalRef,
                discount,
                title,
                description,
                archived,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
