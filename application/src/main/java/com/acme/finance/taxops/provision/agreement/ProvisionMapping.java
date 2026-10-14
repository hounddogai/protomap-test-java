package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a provision mapping and its current status. */
public final class ProvisionMapping {
    private String code;
    private String name;
    private final String glAccount;
    private String checksum;
    private final boolean approved;
    private double principal;
    private final double discount;
    private final String segment;
    private double margin;
    private ProvisionMappingStatus status;

    public ProvisionMapping(
            String code,
            String name,
            String glAccount,
            String checksum,
            boolean approved,
            double principal,
            double discount,
            String segment,
            double margin,
            ProvisionMappingStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.checksum = checksum;
        this.approved = approved;
        this.principal = principal;
        this.discount = discount;
        this.segment = segment;
        this.margin = margin;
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

    public String getGlAccount() {
        return glAccount;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getDiscount() {
        return discount;
    }

    public String getSegment() {
        return segment;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public ProvisionMappingStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionMappingStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ProvisionMappingStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ProvisionMappingStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netValue() {
        return Math.round(margin * principal * 100.0) / 100.0;
    }

    public ProvisionMapping copy() {
        return new ProvisionMapping(
                code,
                name,
                glAccount,
                checksum,
                approved,
                principal,
                discount,
                segment,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
