package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.text.Text;

/** A pending provision metric as the provision team keeps it. */
public final class PendingProvisionMetric {
    private String code;
    private String name;
    private final boolean visible;
    private final double interestRate;
    private int endsAt;
    private String timezone;
    private PendingProvisionMetricStatus status;

    public PendingProvisionMetric(
            String code,
            String name,
            boolean visible,
            double interestRate,
            int endsAt,
            String timezone,
            PendingProvisionMetricStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.interestRate = interestRate;
        this.endsAt = endsAt;
        this.timezone = timezone;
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

    public double getInterestRate() {
        return interestRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public PendingProvisionMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PendingProvisionMetricStatus status) {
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

    public boolean canMoveTo(PendingProvisionMetricStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PendingProvisionMetricStatus.APPROVED || next == PendingProvisionMetricStatus.REJECTED;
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
                return next == PendingProvisionMetricStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingProvisionMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending provision metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveVolume() {
        return Math.round((double) endsAt * interestRate * 100.0) / 100.0;
    }

    public PendingProvisionMetric copy() {
        return new PendingProvisionMetric(code, name, visible, interestRate, endsAt, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
