package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.text.Text;

/** One pool snapshot, with what the planners need to act on it. */
public final class PoolSnapshot {
    private String code;
    private String name;
    private String phone;
    private final int retries;
    private String checksum;
    private final boolean archived;
    private final double budget;
    private final String ownerId;
    private final String unit;
    private int quantity;
    private final String invoiceRef;
    private PoolSnapshotStatus status;

    public PoolSnapshot(
            String code,
            String name,
            String phone,
            int retries,
            String checksum,
            boolean archived,
            double budget,
            String ownerId,
            String unit,
            int quantity,
            String invoiceRef,
            PoolSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.retries = retries;
        this.checksum = checksum;
        this.archived = archived;
        this.budget = budget;
        this.ownerId = ownerId;
        this.unit = unit;
        this.quantity = quantity;
        this.invoiceRef = invoiceRef;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getRetries() {
        return retries;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getBudget() {
        return budget;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getUnit() {
        return unit;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public PoolSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(PoolSnapshotStatus status) {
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

    public boolean canMoveTo(PoolSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PoolSnapshotStatus.APPROVED || next == PoolSnapshotStatus.REJECTED;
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

    public void moveTo(PoolSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedValue() {
        return Math.round((budget + (double) quantity) * 100.0) / 100.0;
    }

    public PoolSnapshot copy() {
        return new PoolSnapshot(
                code,
                name,
                phone,
                retries,
                checksum,
                archived,
                budget,
                ownerId,
                unit,
                quantity,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
