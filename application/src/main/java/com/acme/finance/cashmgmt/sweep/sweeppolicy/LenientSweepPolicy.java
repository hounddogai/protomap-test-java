package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.text.Text;

/** A lenient sweep policy as the sweep team keeps it. */
public final class LenientSweepPolicy {
    private String code;
    private String title;
    private final String timezone;
    private final boolean pinned;
    private final String region;
    private final double amount;
    private LenientSweepPolicyStatus status;

    public LenientSweepPolicy(
            String code,
            String title,
            String timezone,
            boolean pinned,
            String region,
            double amount,
            LenientSweepPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.pinned = pinned;
        this.region = region;
        this.amount = amount;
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

    public String getTimezone() {
        return timezone;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getRegion() {
        return region;
    }

    public double getAmount() {
        return amount;
    }

    public LenientSweepPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(LenientSweepPolicyStatus status) {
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

    public boolean canMoveTo(LenientSweepPolicyStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LenientSweepPolicyStatus.DONE;
            }
            case DONE -> {
                return next == LenientSweepPolicyStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LenientSweepPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient sweep policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return amount;
    }

    public LenientSweepPolicy copy() {
        return new LenientSweepPolicy(code, title, timezone, pinned, region, amount, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
