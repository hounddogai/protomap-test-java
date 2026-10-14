package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a variance slot and its current status. */
public final class VarianceSlot {
    private String code;
    private String name;
    private final boolean visible;
    private final String ledgerCode;
    private String description;
    private int version;
    private int updatedAt;
    private VarianceSlotStatus status;

    public VarianceSlot(
            String code,
            String name,
            boolean visible,
            String ledgerCode,
            String description,
            int version,
            int updatedAt,
            VarianceSlotStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.ledgerCode = ledgerCode;
        this.description = description;
        this.version = version;
        this.updatedAt = updatedAt;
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

    public boolean isVisible() {
        return visible;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public VarianceSlotStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceSlotStatus status) {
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

    public boolean canMoveTo(VarianceSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == VarianceSlotStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == VarianceSlotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(VarianceSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "variance slot", code);
    }

    public double netTotal() {
        return Math.round(((double) version + (double) updatedAt) * 100.0) / 100.0;
    }

    public VarianceSlot copy() {
        return new VarianceSlot(code, name, visible, ledgerCode, description, version, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
