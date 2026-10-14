package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.text.Text;

/** The record of a provision schedule and its current status. */
public final class ProvisionSchedule {
    private String code;
    private String name;
    private double amount;
    private String country;
    private final boolean approved;
    private ProvisionScheduleStatus status;

    public ProvisionSchedule(
            String code,
            String name,
            double amount,
            String country,
            boolean approved,
            ProvisionScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.country = country;
        this.approved = approved;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public boolean isApproved() {
        return approved;
    }

    public ProvisionScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionScheduleStatus status) {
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

    public boolean canMoveTo(ProvisionScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ProvisionScheduleStatus.REJECTED;
            }
            case REJECTED -> {
                return next == ProvisionScheduleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ProvisionScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return amount;
    }

    public ProvisionSchedule copy() {
        return new ProvisionSchedule(code, name, amount, country, approved, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
