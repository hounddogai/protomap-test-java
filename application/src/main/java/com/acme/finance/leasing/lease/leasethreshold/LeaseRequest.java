package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One lease request, with what the planners need to act on it. */
public final class LeaseRequest {
    private String code;
    private final String name;
    private String unit;
    private final String glAccount;
    private double interestRate;
    private final Map<String, String> attributes;
    private final double principal;
    private final int capacity;
    private LeaseRequestStatus status;

    public LeaseRequest(
            String code,
            String name,
            String unit,
            String glAccount,
            double interestRate,
            Map<String, String> attributes,
            double principal,
            int capacity,
            LeaseRequestStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.glAccount = glAccount;
        this.interestRate = interestRate;
        this.attributes = attributes;
        this.principal = principal;
        this.capacity = capacity;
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

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getCapacity() {
        return capacity;
    }

    public LeaseRequestStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseRequestStatus status) {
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

    public boolean canMoveTo(LeaseRequestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LeaseRequestStatus.ACTIVE || next == LeaseRequestStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == LeaseRequestStatus.CLOSED;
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

    public void moveTo(LeaseRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netTotal() {
        return Math.round((interestRate + (double) capacity) * 100.0) / 100.0;
    }

    public LeaseRequest copy() {
        return new LeaseRequest(code, name, unit, glAccount, interestRate, attributes, principal, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
