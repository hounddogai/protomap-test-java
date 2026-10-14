package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.text.Text;

/** A capital call slot. Its code is unique within a tenant. */
public final class CapitalCallSlot {
    private String code;
    private String title;
    private final boolean pinned;
    private String ledgerCode;
    private final String ownerId;
    private final double exposure;
    private CapitalCallSlotStatus status;

    public CapitalCallSlot(
            String code,
            String title,
            boolean pinned,
            String ledgerCode,
            String ownerId,
            double exposure,
            CapitalCallSlotStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.ledgerCode = ledgerCode;
        this.ownerId = ownerId;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getExposure() {
        return exposure;
    }

    public CapitalCallSlotStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallSlotStatus status) {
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

    public boolean canMoveTo(CapitalCallSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == CapitalCallSlotStatus.COMPLETED || next == CapitalCallSlotStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == CapitalCallSlotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capital call slot", code);
    }

    public double measuredValue() {
        return exposure;
    }

    public CapitalCallSlot copy() {
        return new CapitalCallSlot(code, title, pinned, ledgerCode, ownerId, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
