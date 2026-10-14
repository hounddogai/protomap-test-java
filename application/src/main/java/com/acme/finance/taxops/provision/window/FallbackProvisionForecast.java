package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.text.Text;

/** A fallback provision forecast as the provision team keeps it. */
public final class FallbackProvisionForecast {
    private final String code;
    private final String name;
    private final double weight;
    private final String glAccount;
    private final boolean visible;
    private final double minimum;
    private FallbackProvisionForecastStatus status;

    public FallbackProvisionForecast(
            String code,
            String name,
            double weight,
            String glAccount,
            boolean visible,
            double minimum,
            FallbackProvisionForecastStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.glAccount = glAccount;
        this.visible = visible;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMinimum() {
        return minimum;
    }

    public FallbackProvisionForecastStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackProvisionForecastStatus status) {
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

    public boolean canMoveTo(FallbackProvisionForecastStatus next) {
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
                return next == FallbackProvisionForecastStatus.COMPLETED;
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackProvisionForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback provision forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((weight - minimum) * 100.0) / 100.0;
    }

    public FallbackProvisionForecast copy() {
        return new FallbackProvisionForecast(code, name, weight, glAccount, visible, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
