package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.text.Text;

/** The record of a global capital call mapping and its current status. */
public final class GlobalCapitalCallMapping {
    private String code;
    private final String title;
    private int createdAt;
    private final int expiresAt;
    private final String checksum;
    private String category;
    private int updatedAt;
    private final double fxRate;
    private int version;
    private GlobalCapitalCallMappingStatus status;

    public GlobalCapitalCallMapping(
            String code,
            String title,
            int createdAt,
            int expiresAt,
            String checksum,
            String category,
            int updatedAt,
            double fxRate,
            int version,
            GlobalCapitalCallMappingStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.checksum = checksum;
        this.category = category;
        this.updatedAt = updatedAt;
        this.fxRate = fxRate;
        this.version = version;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public GlobalCapitalCallMappingStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCapitalCallMappingStatus status) {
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

    public boolean canMoveTo(GlobalCapitalCallMappingStatus next) {
        switch (status) {
            case OPEN -> {
                return next == GlobalCapitalCallMappingStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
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
                return next == GlobalCapitalCallMappingStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(GlobalCapitalCallMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global capital call mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveVolume() {
        return Math.round(((double) expiresAt - (double) updatedAt) * 100.0) / 100.0;
    }

    public GlobalCapitalCallMapping copy() {
        return new GlobalCapitalCallMapping(
                code,
                title,
                createdAt,
                expiresAt,
                checksum,
                category,
                updatedAt,
                fxRate,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
