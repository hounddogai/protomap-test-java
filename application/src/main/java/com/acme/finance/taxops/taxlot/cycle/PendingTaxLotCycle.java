package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.text.Text;

/** A pending tax lot cycle. Its code is unique within a tenant. */
public final class PendingTaxLotCycle {
    private String code;
    private final String name;
    private final boolean pinned;
    private String description;
    private String glAccount;
    private int quantity;
    private PendingTaxLotCycleStatus status;

    public PendingTaxLotCycle(
            String code,
            String name,
            boolean pinned,
            String description,
            String glAccount,
            int quantity,
            PendingTaxLotCycleStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.description = description;
        this.glAccount = glAccount;
        this.quantity = quantity;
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

    public boolean isPinned() {
        return pinned;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public PendingTaxLotCycleStatus getStatus() {
        return status;
    }

    public void setStatus(PendingTaxLotCycleStatus status) {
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

    public boolean canMoveTo(PendingTaxLotCycleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PendingTaxLotCycleStatus.PUBLISHED || next == PendingTaxLotCycleStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == PendingTaxLotCycleStatus.PUBLISHED || next == PendingTaxLotCycleStatus.RETIRED;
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

    public void moveTo(PendingTaxLotCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending tax lot cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public PendingTaxLotCycle copy() {
        return new PendingTaxLotCycle(code, name, pinned, description, glAccount, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
