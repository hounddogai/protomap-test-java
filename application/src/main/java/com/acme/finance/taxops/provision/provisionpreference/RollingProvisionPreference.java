package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.text.Text;

/** A rolling provision preference. Its code is unique within a tenant. */
public final class RollingProvisionPreference {
    private String code;
    private String title;
    private int capacity;
    private double ceiling;
    private double principal;
    private final String name;
    private final double budget;
    private RollingProvisionPreferenceStatus status;

    public RollingProvisionPreference(
            String code,
            String title,
            int capacity,
            double ceiling,
            double principal,
            String name,
            double budget,
            RollingProvisionPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.ceiling = ceiling;
        this.principal = principal;
        this.name = name;
        this.budget = budget;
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

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public RollingProvisionPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(RollingProvisionPreferenceStatus status) {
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

    public boolean canMoveTo(RollingProvisionPreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RollingProvisionPreferenceStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == RollingProvisionPreferenceStatus.RETIRED;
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

    public void moveTo(RollingProvisionPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling provision preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling provision preference", code);
    }

    public double weightedValue() {
        return Math.round((double) capacity * ceiling * 100.0) / 100.0;
    }

    public RollingProvisionPreference copy() {
        return new RollingProvisionPreference(code, title, capacity, ceiling, principal, name, budget, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
