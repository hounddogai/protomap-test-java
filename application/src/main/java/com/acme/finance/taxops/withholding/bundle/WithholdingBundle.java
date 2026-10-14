package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.text.Text;

/** One withholding bundle, with what the planners need to act on it. */
public final class WithholdingBundle {
    private final String code;
    private final String name;
    private final double ceiling;
    private final double cost;
    private int expiresAt;
    private WithholdingBundleStatus status;

    public WithholdingBundle(
            String code,
            String name,
            double ceiling,
            double cost,
            int expiresAt,
            WithholdingBundleStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.cost = cost;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getCost() {
        return cost;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public WithholdingBundleStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingBundleStatus status) {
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

    public boolean canMoveTo(WithholdingBundleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) expiresAt + ceiling) * 100.0) / 100.0;
    }

    public WithholdingBundle copy() {
        return new WithholdingBundle(code, name, ceiling, cost, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
