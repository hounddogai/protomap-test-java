package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.text.Text;

/** A legacy contract forecast. Its code is unique within a tenant. */
public final class LegacyContractForecast {
    private String code;
    private String title;
    private String checksum;
    private final boolean pinned;
    private final int attempts;
    private final double maximum;
    private LegacyContractForecastStatus status;

    public LegacyContractForecast(
            String code,
            String title,
            String checksum,
            boolean pinned,
            int attempts,
            double maximum,
            LegacyContractForecastStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.pinned = pinned;
        this.attempts = attempts;
        this.maximum = maximum;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMaximum() {
        return maximum;
    }

    public LegacyContractForecastStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyContractForecastStatus status) {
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

    public boolean canMoveTo(LegacyContractForecastStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LegacyContractForecastStatus.APPROVED;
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
                return next == LegacyContractForecastStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LegacyContractForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy contract forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netVolume() {
        return Math.round((double) attempts * maximum * 100.0) / 100.0;
    }

    public LegacyContractForecast copy() {
        return new LegacyContractForecast(code, title, checksum, pinned, attempts, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
