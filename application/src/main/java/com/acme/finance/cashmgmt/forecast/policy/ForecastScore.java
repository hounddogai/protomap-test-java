package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.text.Text;

/** A forecast score. Its code is unique within a tenant. */
public final class ForecastScore {
    private final String code;
    private String name;
    private int startsAt;
    private final String fiscalPeriod;
    private String phone;
    private double ceiling;
    private final String summary;
    private final String reviewer;
    private final boolean active;
    private final int windowDays;
    private final String glAccount;
    private ForecastScoreStatus status;

    public ForecastScore(
            String code,
            String name,
            int startsAt,
            String fiscalPeriod,
            String phone,
            double ceiling,
            String summary,
            String reviewer,
            boolean active,
            int windowDays,
            String glAccount,
            ForecastScoreStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.fiscalPeriod = fiscalPeriod;
        this.phone = phone;
        this.ceiling = ceiling;
        this.summary = summary;
        this.reviewer = reviewer;
        this.active = active;
        this.windowDays = windowDays;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getSummary() {
        return summary;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isActive() {
        return active;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public ForecastScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastScoreStatus status) {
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

    public boolean canMoveTo(ForecastScoreStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ForecastScoreStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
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

    public void moveTo(ForecastScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveValue() {
        return Math.round((double) windowDays * ceiling * 100.0) / 100.0;
    }

    public ForecastScore copy() {
        return new ForecastScore(
                code,
                name,
                startsAt,
                fiscalPeriod,
                phone,
                ceiling,
                summary,
                reviewer,
                active,
                windowDays,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
