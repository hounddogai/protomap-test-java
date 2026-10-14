package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.text.Text;

/** One manual vendor spend variance, with what the planners need to act on it. */
public final class ManualVendorSpendVariance {
    private final String code;
    private final String title;
    private int createdAt;
    private double ratio;
    private int durationMinutes;
    private ManualVendorSpendVarianceStatus status;

    public ManualVendorSpendVariance(
            String code,
            String title,
            int createdAt,
            double ratio,
            int durationMinutes,
            ManualVendorSpendVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.ratio = ratio;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public ManualVendorSpendVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ManualVendorSpendVarianceStatus status) {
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

    public boolean canMoveTo(ManualVendorSpendVarianceStatus next) {
        switch (status) {
            case NEW -> {
                return next == ManualVendorSpendVarianceStatus.QUEUED || next == ManualVendorSpendVarianceStatus.FAILED;
            }
            case QUEUED -> {
                return next == ManualVendorSpendVarianceStatus.RUNNING;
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

    public void moveTo(ManualVendorSpendVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual vendor spend variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedValue() {
        return Math.round((ratio - (double) durationMinutes) * 100.0) / 100.0;
    }

    public ManualVendorSpendVariance copy() {
        return new ManualVendorSpendVariance(code, title, createdAt, ratio, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
