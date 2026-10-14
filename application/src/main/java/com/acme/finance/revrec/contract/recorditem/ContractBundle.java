package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.text.Text;

/** A contract bundle as the contract team keeps it. */
public final class ContractBundle {
    private String code;
    private String name;
    private int revision;
    private final boolean active;
    private String timezone;
    private final String phone;
    private final String currency;
    private ContractBundleStatus status;

    public ContractBundle(
            String code,
            String name,
            int revision,
            boolean active,
            String timezone,
            String phone,
            String currency,
            ContractBundleStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.active = active;
        this.timezone = timezone;
        this.phone = phone;
        this.currency = currency;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isActive() {
        return active;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getPhone() {
        return phone;
    }

    public String getCurrency() {
        return currency;
    }

    public ContractBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ContractBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ContractBundleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ContractBundleStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == ContractBundleStatus.RESOLVED || next == ContractBundleStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ContractBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ContractBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public ContractBundle copy() {
        return new ContractBundle(code, name, revision, active, timezone, phone, currency, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
