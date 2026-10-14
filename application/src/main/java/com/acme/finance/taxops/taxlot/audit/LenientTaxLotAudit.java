package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.text.Text;

/** One lenient tax lot audit, with what the planners need to act on it. */
public final class LenientTaxLotAudit {
    private String code;
    private final String name;
    private String title;
    private int startsAt;
    private String entityCode;
    private final String segment;
    private final String region;
    private final String summary;
    private LenientTaxLotAuditStatus status;

    public LenientTaxLotAudit(
            String code,
            String name,
            String title,
            int startsAt,
            String entityCode,
            String segment,
            String region,
            String summary,
            LenientTaxLotAuditStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.startsAt = startsAt;
        this.entityCode = entityCode;
        this.segment = segment;
        this.region = region;
        this.summary = summary;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getSegment() {
        return segment;
    }

    public String getRegion() {
        return region;
    }

    public String getSummary() {
        return summary;
    }

    public LenientTaxLotAuditStatus getStatus() {
        return status;
    }

    public void setStatus(LenientTaxLotAuditStatus status) {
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

    public boolean canMoveTo(LenientTaxLotAuditStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientTaxLotAuditStatus.RUNNING || next == LenientTaxLotAuditStatus.DONE;
            }
            case QUEUED -> {
                return next == LenientTaxLotAuditStatus.DONE || next == LenientTaxLotAuditStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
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

    public void moveTo(LenientTaxLotAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient tax lot audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return (double) startsAt;
    }

    public LenientTaxLotAudit copy() {
        return new LenientTaxLotAudit(code, name, title, startsAt, entityCode, segment, region, summary, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
