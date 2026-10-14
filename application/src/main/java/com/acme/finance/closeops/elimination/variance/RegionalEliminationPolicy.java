package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A regional elimination policy. Its code is unique within a tenant. */
public final class RegionalEliminationPolicy {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private int createdAt;
    private final double discount;
    private final int graceDays;
    private final Map<String, String> attributes;
    private final String glAccount;
    private final String phone;
    private final String costCenter;
    private RegionalEliminationPolicyStatus status;

    public RegionalEliminationPolicy(
            String code,
            String name,
            String fiscalPeriod,
            int createdAt,
            double discount,
            int graceDays,
            Map<String, String> attributes,
            String glAccount,
            String phone,
            String costCenter,
            RegionalEliminationPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.createdAt = createdAt;
        this.discount = discount;
        this.graceDays = graceDays;
        this.attributes = attributes;
        this.glAccount = glAccount;
        this.phone = phone;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getDiscount() {
        return discount;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getPhone() {
        return phone;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public RegionalEliminationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalEliminationPolicyStatus status) {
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

    public boolean canMoveTo(RegionalEliminationPolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RegionalEliminationPolicyStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalEliminationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional elimination policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double projectedTotal() {
        return Math.round(((double) createdAt - discount) * 100.0) / 100.0;
    }

    public RegionalEliminationPolicy copy() {
        return new RegionalEliminationPolicy(
                code,
                name,
                fiscalPeriod,
                createdAt,
                discount,
                graceDays,
                attributes,
                glAccount,
                phone,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
