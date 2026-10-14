package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.text.Text;

/** One capped nexus window, with what the planners need to act on it. */
public final class CappedNexusWindow {
    private final String code;
    private final String name;
    private final String region;
    private final int priority;
    private final String phone;
    private final String externalRef;
    private CappedNexusWindowStatus status;

    public CappedNexusWindow(
            String code,
            String name,
            String region,
            int priority,
            String phone,
            String externalRef,
            CappedNexusWindowStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.priority = priority;
        this.phone = phone;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public int getPriority() {
        return priority;
    }

    public String getPhone() {
        return phone;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public CappedNexusWindowStatus getStatus() {
        return status;
    }

    public void setStatus(CappedNexusWindowStatus status) {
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

    public boolean canMoveTo(CappedNexusWindowStatus next) {
        switch (status) {
            case NEW -> {
                return next == CappedNexusWindowStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CappedNexusWindowStatus.DONE;
            }
            case DONE -> {
                return next == CappedNexusWindowStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CappedNexusWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped nexus window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped nexus window", code);
    }

    public double measuredValue() {
        return (double) priority;
    }

    public CappedNexusWindow copy() {
        return new CappedNexusWindow(code, name, region, priority, phone, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
