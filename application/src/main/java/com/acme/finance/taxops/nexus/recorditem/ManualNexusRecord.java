package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a manual nexus record and its current status. */
public final class ManualNexusRecord {
    private final String code;
    private final String label;
    private int expiresAt;
    private final List<String> tags;
    private final int updatedAt;
    private String fiscalPeriod;
    private String region;
    private ManualNexusRecordStatus status;

    public ManualNexusRecord(
            String code,
            String label,
            int expiresAt,
            List<String> tags,
            int updatedAt,
            String fiscalPeriod,
            String region,
            ManualNexusRecordStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.tags = tags;
        this.updatedAt = updatedAt;
        this.fiscalPeriod = fiscalPeriod;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public ManualNexusRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ManualNexusRecordStatus status) {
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

    public boolean canMoveTo(ManualNexusRecordStatus next) {
        switch (status) {
            case NEW -> {
                return next == ManualNexusRecordStatus.QUEUED || next == ManualNexusRecordStatus.DONE;
            }
            case QUEUED -> {
                return next == ManualNexusRecordStatus.DONE;
            }
            case RUNNING -> {
                return next == ManualNexusRecordStatus.DONE || next == ManualNexusRecordStatus.FAILED;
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

    public void moveTo(ManualNexusRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual nexus record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedTotal() {
        return Math.round(((double) updatedAt - (double) expiresAt) * 100.0) / 100.0;
    }

    public ManualNexusRecord copy() {
        return new ManualNexusRecord(code, label, expiresAt, tags, updatedAt, fiscalPeriod, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
