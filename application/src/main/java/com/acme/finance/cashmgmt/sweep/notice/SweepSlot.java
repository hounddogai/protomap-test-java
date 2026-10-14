package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.text.Text;

/** A sweep slot. Its code is unique within a tenant. */
public final class SweepSlot {
    private String code;
    private final String name;
    private int windowDays;
    private String source;
    private final String counterparty;
    private int version;
    private SweepSlotStatus status;

    public SweepSlot(
            String code,
            String name,
            int windowDays,
            String source,
            String counterparty,
            int version,
            SweepSlotStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.source = source;
        this.counterparty = counterparty;
        this.version = version;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public SweepSlotStatus getStatus() {
        return status;
    }

    public void setStatus(SweepSlotStatus status) {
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

    public boolean canMoveTo(SweepSlotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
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

    public void moveTo(SweepSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveValue() {
        return Math.round(((double) version - (double) windowDays) * 100.0) / 100.0;
    }

    public SweepSlot copy() {
        return new SweepSlot(code, name, windowDays, source, counterparty, version, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
