package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.text.Text;

/** A strict template score. Its code is unique within a tenant. */
public final class StrictTemplateScore {
    private String code;
    private String name;
    private int version;
    private final String timezone;
    private String phone;
    private StrictTemplateScoreStatus status;

    public StrictTemplateScore(
            String code,
            String name,
            int version,
            String timezone,
            String phone,
            StrictTemplateScoreStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.timezone = timezone;
        this.phone = phone;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public StrictTemplateScoreStatus getStatus() {
        return status;
    }

    public void setStatus(StrictTemplateScoreStatus status) {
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

    public boolean canMoveTo(StrictTemplateScoreStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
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
                return next == StrictTemplateScoreStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StrictTemplateScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict template score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return (double) version;
    }

    public StrictTemplateScore copy() {
        return new StrictTemplateScore(code, name, version, timezone, phone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
