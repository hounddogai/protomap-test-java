package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.text.Text;

/** A regional tax return profile as the tax return team keeps it. */
public final class RegionalTaxReturnProfile {
    private String code;
    private String title;
    private double principal;
    private final double budget;
    private double weight;
    private final double fxRate;
    private String timezone;
    private final String channel;
    private final int capacity;
    private RegionalTaxReturnProfileStatus status;

    public RegionalTaxReturnProfile(
            String code,
            String title,
            double principal,
            double budget,
            double weight,
            double fxRate,
            String timezone,
            String channel,
            int capacity,
            RegionalTaxReturnProfileStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.budget = budget;
        this.weight = weight;
        this.fxRate = fxRate;
        this.timezone = timezone;
        this.channel = channel;
        this.capacity = capacity;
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

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getBudget() {
        return budget;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getChannel() {
        return channel;
    }

    public int getCapacity() {
        return capacity;
    }

    public RegionalTaxReturnProfileStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalTaxReturnProfileStatus status) {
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

    public boolean canMoveTo(RegionalTaxReturnProfileStatus next) {
        switch (status) {
            case NEW -> {
                return next == RegionalTaxReturnProfileStatus.QUEUED || next == RegionalTaxReturnProfileStatus.RUNNING;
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
                    case DONE -> {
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

    public void moveTo(RegionalTaxReturnProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional tax return profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional tax return profile", code);
    }

    public double projectedLoad() {
        return Math.round((budget - fxRate) * 100.0) / 100.0;
    }

    public RegionalTaxReturnProfile copy() {
        return new RegionalTaxReturnProfile(
                code,
                title,
                principal,
                budget,
                weight,
                fxRate,
                timezone,
                channel,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
