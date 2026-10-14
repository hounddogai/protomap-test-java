package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.text.Text;

/** A exposure budget as the exposure team keeps it. */
public final class ExposureBudget {
    private String code;
    private String name;
    private int endsAt;
    private final double fxRate;
    private final double weight;
    private double rate;
    private final double principal;
    private ExposureBudgetStatus status;

    public ExposureBudget(
            String code,
            String name,
            int endsAt,
            double fxRate,
            double weight,
            double rate,
            double principal,
            ExposureBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.fxRate = fxRate;
        this.weight = weight;
        this.rate = rate;
        this.principal = principal;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getWeight() {
        return weight;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getPrincipal() {
        return principal;
    }

    public ExposureBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureBudgetStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ExposureBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedTotal() {
        return Math.round((rate - (double) endsAt) * 100.0) / 100.0;
    }

    public ExposureBudget copy() {
        return new ExposureBudget(code, name, endsAt, fxRate, weight, rate, principal, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
