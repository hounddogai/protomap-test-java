package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.text.Text;

/** A legacy scenario request as the scenario team keeps it. */
public final class LegacyScenarioRequest {
    private String code;
    private final String title;
    private final double principal;
    private String unit;
    private final boolean visible;
    private String contactEmail;
    private double margin;
    private final String checksum;
    private final String locale;
    private LegacyScenarioRequestStatus status;

    public LegacyScenarioRequest(
            String code,
            String title,
            double principal,
            String unit,
            boolean visible,
            String contactEmail,
            double margin,
            String checksum,
            String locale,
            LegacyScenarioRequestStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.unit = unit;
        this.visible = visible;
        this.contactEmail = contactEmail;
        this.margin = margin;
        this.checksum = checksum;
        this.locale = locale;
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

    public double getPrincipal() {
        return principal;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getLocale() {
        return locale;
    }

    public LegacyScenarioRequestStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyScenarioRequestStatus status) {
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

    public boolean canMoveTo(LegacyScenarioRequestStatus next) {
        switch (status) {
            case NEW -> {
                return next == LegacyScenarioRequestStatus.QUEUED || next == LegacyScenarioRequestStatus.FAILED;
            }
            case QUEUED -> {
                return next == LegacyScenarioRequestStatus.DONE;
            }
            case RUNNING -> {
                return next == LegacyScenarioRequestStatus.DONE || next == LegacyScenarioRequestStatus.FAILED;
            }
            case DONE -> {
                return next == LegacyScenarioRequestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LegacyScenarioRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy scenario request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveTotal() {
        return Math.round((principal + margin) * 100.0) / 100.0;
    }

    public LegacyScenarioRequest copy() {
        return new LegacyScenarioRequest(
                code,
                title,
                principal,
                unit,
                visible,
                contactEmail,
                margin,
                checksum,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
