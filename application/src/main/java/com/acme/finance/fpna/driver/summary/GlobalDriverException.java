package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.text.Text;

/** One global driver exception, with what the planners need to act on it. */
public final class GlobalDriverException {
    private String code;
    private String title;
    private final double fxRate;
    private String notes;
    private String summary;
    private double cost;
    private final String country;
    private final String counterparty;
    private final double discount;
    private GlobalDriverExceptionStatus status;

    public GlobalDriverException(
            String code,
            String title,
            double fxRate,
            String notes,
            String summary,
            double cost,
            String country,
            String counterparty,
            double discount,
            GlobalDriverExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.notes = notes;
        this.summary = summary;
        this.cost = cost;
        this.country = country;
        this.counterparty = counterparty;
        this.discount = discount;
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

    public double getFxRate() {
        return fxRate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getCountry() {
        return country;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getDiscount() {
        return discount;
    }

    public GlobalDriverExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalDriverExceptionStatus status) {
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

    public boolean canMoveTo(GlobalDriverExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                return next == GlobalDriverExceptionStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == GlobalDriverExceptionStatus.PUBLISHED || next == GlobalDriverExceptionStatus.RETIRED;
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

    public void moveTo(GlobalDriverExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global driver exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedTotal() {
        return Math.round((cost + discount) * 100.0) / 100.0;
    }

    public GlobalDriverException copy() {
        return new GlobalDriverException(
                code,
                title,
                fxRate,
                notes,
                summary,
                cost,
                country,
                counterparty,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
