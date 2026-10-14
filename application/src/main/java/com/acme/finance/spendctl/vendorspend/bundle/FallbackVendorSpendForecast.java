package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.text.Text;

/** One fallback vendor spend forecast, with what the planners need to act on it. */
public final class FallbackVendorSpendForecast {
    private String code;
    private final String name;
    private int version;
    private final double ceiling;
    private final boolean pinned;
    private FallbackVendorSpendForecastStatus status;

    public FallbackVendorSpendForecast(
            String code,
            String name,
            int version,
            double ceiling,
            boolean pinned,
            FallbackVendorSpendForecastStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.ceiling = ceiling;
        this.pinned = pinned;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isPinned() {
        return pinned;
    }

    public FallbackVendorSpendForecastStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackVendorSpendForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackVendorSpendForecastStatus next) {
        switch (status) {
            case IDLE -> {
                return next == FallbackVendorSpendForecastStatus.READY || next == FallbackVendorSpendForecastStatus.DRAINING;
            }
            case WARMING -> {
                return next == FallbackVendorSpendForecastStatus.READY || next == FallbackVendorSpendForecastStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == FallbackVendorSpendForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FallbackVendorSpendForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback vendor spend forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netLoad() {
        return Math.round((ceiling + (double) version) * 100.0) / 100.0;
    }

    public FallbackVendorSpendForecast copy() {
        return new FallbackVendorSpendForecast(code, name, version, ceiling, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
