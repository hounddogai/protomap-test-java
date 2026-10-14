package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.text.Text;

/** The record of a nav quota and its current status. */
public final class NavQuota {
    private String code;
    private String label;
    private String fiscalPeriod;
    private final double exposure;
    private final int quantity;
    private final String glAccount;
    private final String description;
    private final boolean approved;
    private final String checksum;
    private NavQuotaStatus status;

    public NavQuota(
            String code,
            String label,
            String fiscalPeriod,
            double exposure,
            int quantity,
            String glAccount,
            String description,
            boolean approved,
            String checksum,
            NavQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.exposure = exposure;
        this.quantity = quantity;
        this.glAccount = glAccount;
        this.description = description;
        this.approved = approved;
        this.checksum = checksum;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getExposure() {
        return exposure;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getDescription() {
        return description;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getChecksum() {
        return checksum;
    }

    public NavQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(NavQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NavQuotaStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NavQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "nav quota", code);
    }

    public double weightedValue() {
        return Math.round((double) quantity * exposure * 100.0) / 100.0;
    }

    public NavQuota copy() {
        return new NavQuota(
                code,
                label,
                fiscalPeriod,
                exposure,
                quantity,
                glAccount,
                description,
                approved,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
