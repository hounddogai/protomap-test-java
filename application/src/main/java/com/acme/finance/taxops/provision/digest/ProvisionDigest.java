package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.text.Text;

/** A provision digest as the provision team keeps it. */
public final class ProvisionDigest {
    private String code;
    private String name;
    private final double discount;
    private String entityCode;
    private String category;
    private final double taxRate;
    private int limit;
    private ProvisionDigestStatus status;

    public ProvisionDigest(
            String code,
            String name,
            double discount,
            String entityCode,
            String category,
            double taxRate,
            int limit,
            ProvisionDigestStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.entityCode = entityCode;
        this.category = category;
        this.taxRate = taxRate;
        this.limit = limit;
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

    public double getDiscount() {
        return discount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public ProvisionDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionDigestStatus status) {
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

    public boolean canMoveTo(ProvisionDigestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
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

    public void moveTo(ProvisionDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "provision digest", code);
    }

    public double projectedExposure() {
        return Math.round(((double) limit - discount) * 100.0) / 100.0;
    }

    public ProvisionDigest copy() {
        return new ProvisionDigest(code, name, discount, entityCode, category, taxRate, limit, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
