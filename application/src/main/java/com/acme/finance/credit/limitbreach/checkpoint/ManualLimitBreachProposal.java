package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One manual limit breach proposal, with what the planners need to act on it. */
public final class ManualLimitBreachProposal {
    private final String code;
    private final String label;
    private String glAccount;
    private String costCenter;
    private final Map<String, String> attributes;
    private final String checksum;
    private final String unit;
    private double amount;
    private final double floorValue;
    private int version;
    private ManualLimitBreachProposalStatus status;

    public ManualLimitBreachProposal(
            String code,
            String label,
            String glAccount,
            String costCenter,
            Map<String, String> attributes,
            String checksum,
            String unit,
            double amount,
            double floorValue,
            int version,
            ManualLimitBreachProposalStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.costCenter = costCenter;
        this.attributes = attributes;
        this.checksum = checksum;
        this.unit = unit;
        this.amount = amount;
        this.floorValue = floorValue;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getUnit() {
        return unit;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public ManualLimitBreachProposalStatus getStatus() {
        return status;
    }

    public void setStatus(ManualLimitBreachProposalStatus status) {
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

    public boolean canMoveTo(ManualLimitBreachProposalStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ManualLimitBreachProposalStatus.PENDING || next == ManualLimitBreachProposalStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == ManualLimitBreachProposalStatus.ACTIVE || next == ManualLimitBreachProposalStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == ManualLimitBreachProposalStatus.SUSPENDED;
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

    public void moveTo(ManualLimitBreachProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual limit breach proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual limit breach proposal", code);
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

    public double effectiveTotal() {
        return Math.round((double) version * floorValue * 100.0) / 100.0;
    }

    public ManualLimitBreachProposal copy() {
        return new ManualLimitBreachProposal(
                code,
                label,
                glAccount,
                costCenter,
                attributes,
                checksum,
                unit,
                amount,
                floorValue,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
