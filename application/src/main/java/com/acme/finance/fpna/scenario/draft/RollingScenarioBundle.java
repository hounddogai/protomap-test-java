package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.text.Text;

/** A rolling scenario bundle as the scenario team keeps it. */
public final class RollingScenarioBundle {
    private final String code;
    private String title;
    private int version;
    private final String timezone;
    private final String ownerId;
    private int retries;
    private final double amount;
    private RollingScenarioBundleStatus status;

    public RollingScenarioBundle(
            String code,
            String title,
            int version,
            String timezone,
            String ownerId,
            int retries,
            double amount,
            RollingScenarioBundleStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.timezone = timezone;
        this.ownerId = ownerId;
        this.retries = retries;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getAmount() {
        return amount;
    }

    public RollingScenarioBundleStatus getStatus() {
        return status;
    }

    public void setStatus(RollingScenarioBundleStatus status) {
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

    public boolean canMoveTo(RollingScenarioBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RollingScenarioBundleStatus.REJECTED || next == RollingScenarioBundleStatus.WITHDRAWN;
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

    public void moveTo(RollingScenarioBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling scenario bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedExposure() {
        return Math.round(amount * (double) version * 100.0) / 100.0;
    }

    public RollingScenarioBundle copy() {
        return new RollingScenarioBundle(code, title, version, timezone, ownerId, retries, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
