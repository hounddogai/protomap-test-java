package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.text.Text;

/** One seasonal filing tier, with what the planners need to act on it. */
public final class SeasonalFilingTier {
    private String code;
    private String label;
    private final int tenorDays;
    private int retries;
    private String phone;
    private SeasonalFilingTierStatus status;

    public SeasonalFilingTier(
            String code,
            String label,
            int tenorDays,
            int retries,
            String phone,
            SeasonalFilingTierStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.retries = retries;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public SeasonalFilingTierStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalFilingTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalFilingTierStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SeasonalFilingTierStatus.SUSPENDED || next == SeasonalFilingTierStatus.CLOSED;
            }
            case PENDING -> {
                return next == SeasonalFilingTierStatus.ACTIVE || next == SeasonalFilingTierStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalFilingTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal filing tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netVolume() {
        return Math.round(((double) tenorDays + (double) retries) * 100.0) / 100.0;
    }

    public SeasonalFilingTier copy() {
        return new SeasonalFilingTier(code, label, tenorDays, retries, phone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
